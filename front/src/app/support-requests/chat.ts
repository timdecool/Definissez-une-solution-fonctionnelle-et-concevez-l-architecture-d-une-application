import { Injectable } from '@angular/core';
import {Message} from './chat/Message';
import {Observable, Subject} from 'rxjs';
import {Client} from '@stomp/stompjs';

@Injectable({
  providedIn: 'root',
})
export class Chat {
  private client: Client;
  private messageSubject = new Subject<Message>();

  constructor() {
    this.client = new Client({
      brokerURL: ('ws://localhost:8080/chat-ws'),
      reconnectDelay: 5000,
      onConnect: () => {
        console.log("plugged")
        this.client.subscribe('/topic/chat', message => {
          this.messageSubject.next(JSON.parse(message.body));
          console.log(message.body);
        });
      },
      onStompError: frame => {
        console.error(frame);
      }
    })
    this.client.activate();
  }

  sendMessage(message: Message) {
    this.client.publish({
      destination: '/app/chat',
      body: message.content
    });
  }

  getMessages(): Observable<Message> {
    return this.messageSubject.asObservable();
  }

  closeConnection() {
    this.client.deactivate();
  }
}
