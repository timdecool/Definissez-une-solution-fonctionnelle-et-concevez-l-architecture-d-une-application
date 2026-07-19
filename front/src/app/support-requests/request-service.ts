import {inject, Injectable} from '@angular/core';
import {ApiService} from '../api-service';
import {Observable} from 'rxjs';
import {Chat} from './chat/Chat';
import {Message} from './chat/Message';

@Injectable({
  providedIn: 'root',
})
export class RequestService {

  apiService = inject(ApiService);

   getChats(): Observable<Chat[]> {
     return this.apiService.get('support-requests/chats');
   }

   getAllChats(): Observable<Chat[]> {
     return this.apiService.get('support-requests/chats/all');
   }

   createChat(): Observable<Chat> {
     return this.apiService.post<Chat>('support-requests/chats', null);
   }

   getChatMessages(chatId: string): Observable<Message[]> {
     return this.apiService.get<Message[]>(`support-requests/chats/${chatId}`);
   }

}
