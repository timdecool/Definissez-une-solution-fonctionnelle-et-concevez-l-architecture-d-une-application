import {Component, inject, signal} from '@angular/core';
import {FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {Message} from '../Message';
import {formatDate} from '@angular/common';
import {Chat} from '../../chat';
import {Subscription} from 'rxjs';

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
  protected readonly title = signal('Chat en direct');

  chat = inject(Chat);
  private messageSubscription!: Subscription;

  messages = signal<Message[]>([]);

  ngOnInit(): void {
    this.chat.connect();
    this.messageSubscription = this.chat.getMessages().subscribe(message => {
      this.messages.set([...this.messages(), message]);
    })
  }

  ngOnDestroy(): void {
    this.messageSubscription.unsubscribe();
    this.chat.closeConnection();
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

      this.chat.sendMessage(message as Message);
      this.messageForm.reset();
    }
  }
}
