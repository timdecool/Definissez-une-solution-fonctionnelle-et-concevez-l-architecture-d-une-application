import {inject, Injectable} from '@angular/core';
import {Message} from './Message';
import {Observable, Subject} from 'rxjs';
import {Client} from '@stomp/stompjs';
import {AuthService} from '../../account/login/auth-service';

@Injectable({
  providedIn: 'root',
})
export class ChatService {
  private client!: Client;
  private messageSubject = new Subject<Message>();
  authService = inject(AuthService)

  connect(): void {
    this.client = new Client({
      brokerURL: ('ws://localhost:8080/chat-ws'),
      connectHeaders: { Authorization: `Bearer ${this.authService.getToken()}`},
      reconnectDelay: 5000,
      onConnect: () => {
        console.log("plugged", this.authService.getToken())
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
