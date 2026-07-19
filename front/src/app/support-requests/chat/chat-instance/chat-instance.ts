import {Component, inject, signal} from '@angular/core';
import {FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {Message} from '../Message';
import {ChatService} from '../chat-service';
import {Subscription} from 'rxjs';
import {ActivatedRoute} from '@angular/router';
import {RequestService} from '../../request-service';

@Component({
  selector: 'app-chat-instance',
  imports: [
    FormsModule,
    ReactiveFormsModule
  ],
  templateUrl: './chat-instance.html',
  styleUrl: './chat-instance.css',
  standalone: true
})
export class ChatInstance {
  protected readonly title = signal('ChatService en direct');

  chatService = inject(ChatService);
  requestService = inject(RequestService);
  route = inject(ActivatedRoute);
  private messageSubscription!: Subscription;

  messages = signal<Message[]>([]);

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];
    this.requestService.getChatMessages(id).subscribe(messages => {
      this.messages.set(messages);
    })
    this.chatService.connect();
    this.messageSubscription = this.chatService.getMessages().subscribe(message => {
      this.messages.set([...this.messages(), message]);
    })
  }

  ngOnDestroy(): void {
    this.messageSubscription.unsubscribe();
    this.chatService.closeConnection();
  }

  messageForm = new FormGroup({
    message: new FormControl('', Validators.required)
  });

  sendMessage() {
    if (this.messageForm.valid) {
      const message = {
        id: this.messages().length + 1,
        content: this.messageForm.value.message,
        author: "me",
        createdAt: new Date(),
      };

      this.chatService.sendMessage(message as Message);
      this.messageForm.reset();
    }
  }
}
