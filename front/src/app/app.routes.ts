import { Routes } from '@angular/router';
import {ChatInstance} from './support-requests/chat/chat-instance/chat-instance';
import {LoginForm} from './account/login/login-form/login-form';
import {Home} from './account/home/home';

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
    path: 'chat',
    component: ChatInstance
  }
];
