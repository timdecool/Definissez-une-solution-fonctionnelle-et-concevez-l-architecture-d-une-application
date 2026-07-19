import { Routes } from '@angular/router';
import {ChatInstance} from './support-requests/chat/chat-instance/chat-instance';
import {LoginForm} from './account/login/login-form/login-form';
import {Home} from './account/home/home';
import {ChatList} from './support-requests/chat/chat-list/chat-list';

export const routes: Routes = [
  {
    path: '',
    component: Home
  },
  {
    path: 'login',
    component: LoginForm
  },
  {
    path: 'requests',
    component: ChatList
  },
  {
    path: 'chat/:id',
    component: ChatInstance
  }
];
