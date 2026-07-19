import {Component, inject, signal} from '@angular/core';
import {ChatService} from '../chat-service';
import {Chat} from '../Chat';
import {RequestService} from '../../request-service';
import {Router} from '@angular/router';
import {DatePipe} from '@angular/common';

@Component({
  selector: 'app-chat-list',
  imports: [
    DatePipe
  ],
  templateUrl: './chat-list.html',
  styleUrl: './chat-list.css',
  standalone: true
})
export class ChatList {

  requestService = inject(RequestService);
  router = inject(Router);
  chatHistory = signal<Chat[]>([]);

  ngOnInit() {
    this.requestService.getChats().subscribe(chats => {
      this.chatHistory.set(chats);
    });
  }

  createChat() {
    this.requestService.createChat().subscribe(chat => {
      this.router.navigate(['/chat/' + chat.requestId]);
    })
  }

  readChat(id: string) {
    this.router.navigate(['/chat/' + id]);
  }



}
