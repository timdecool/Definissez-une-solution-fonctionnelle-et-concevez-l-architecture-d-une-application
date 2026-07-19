import {Component, inject, signal} from '@angular/core';
import {FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {Message} from '../Message';
import {ChatService} from '../chat-service';
import {Subscription} from 'rxjs';
import {ActivatedRoute} from '@angular/router';
import {RequestService} from '../../request-service';
import {DatePipe} from '@angular/common';

@Component({
  selector: 'app-chat-instance',
  imports: [
    FormsModule,
    ReactiveFormsModule,
    DatePipe
  ],
  templateUrl: './chat-instance.html',
  styleUrl: './chat-instance.css',
  standalone: true
})
export class ChatInstance {
  protected readonly title = signal('ChatService en direct');

  requestId!: string;
  chatService = inject(ChatService);
  requestService = inject(RequestService);
  route = inject(ActivatedRoute);
  private messageSubscription!: Subscription;

  messages = signal<Message[]>([]);

  ngOnInit(): void {
    this.requestId = this.route.snapshot.params['id'];
    this.requestService.getChatMessages(this.requestId).subscribe(messages => {
      this.messages.set(messages);
    })
    this.chatService.connect(this.requestId);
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
    const content = this.messageForm.value.message
    if (this.messageForm.valid && content) {
      const message: Partial<Message> = {
        requestId: this.requestId,
        content: content,
        authorType: "CLIENT"
      };

      this.chatService.sendMessage(this.requestId, message as Message);
      this.messageForm.reset();
    }
  }

  isClientMessage(message: Message): boolean {
    return message.authorType == 'Client'
  }
}
