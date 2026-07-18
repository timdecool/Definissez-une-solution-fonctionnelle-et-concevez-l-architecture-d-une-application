import { Routes } from '@angular/router';
import {ChatInstance} from './support-requests/chat/chat-instance/chat-instance';

export const routes: Routes = [
  {
    path: 'chat',
    component: ChatInstance
  }
];
