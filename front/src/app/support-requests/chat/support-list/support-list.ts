import {Component, inject, signal} from '@angular/core';
import {RequestService} from '../../request-service';
import {Router} from '@angular/router';
import {Chat} from '../Chat';
import {DatePipe} from '@angular/common';

@Component({
  selector: 'app-support-list',
  imports: [
    DatePipe
  ],
  templateUrl: './support-list.html',
  styleUrl: './support-list.css',
  standalone: true
})
export class SupportList {
  requestService = inject(RequestService);
  router = inject(Router);
  requestList = signal<Chat[]>([]);

  ngOnInit() {
    this.requestService.getAllChats().subscribe(chats => {
      this.requestList.set(chats);
    });
  }

  readChat(id: string) {
    this.router.navigate(['/chat/' + id]);
  }
}
