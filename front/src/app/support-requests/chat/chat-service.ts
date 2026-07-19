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

  connect(requestId: string): void {
    this.client = new Client({
      brokerURL: ('ws://localhost:8080/chat-ws'),
      connectHeaders: { Authorization: `Bearer ${this.authService.getToken()}`},
      reconnectDelay: 5000,
      onConnect: () => {
        this.client.subscribe(`/topic/chat/${requestId}`, message => {
          this.messageSubject.next(JSON.parse(message.body));
        });
      },
      onStompError: frame => {
        console.error(frame);
      }
    })
    this.client.activate();
  }

  sendMessage(requestId: string, message: Message) {
    this.client.publish({
      destination: `/app/chat/${requestId}/send`,
      body: JSON.stringify(message)
    });
  }

  getMessages(): Observable<Message> {
    return this.messageSubject.asObservable();
  }

  closeConnection() {
    this.client.deactivate();
  }
}
