import {Component, inject} from '@angular/core';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {AuthService} from '../auth-service';
import {AuthRequest} from '../AuthRequest';

@Component({
  selector: 'app-login-form',
  imports: [
    ReactiveFormsModule
  ],
  templateUrl: './login-form.html',
  styleUrl: './login-form.css',
  standalone: true
})
export class LoginForm {
  authService = inject(AuthService);

  loginForm = new FormGroup({
    login: new FormControl('', [Validators.required]),
    password: new FormControl('', [Validators.required])
  });

  login() {
    if(this.loginForm.invalid) return;
    this.authService.login(this.loginForm.value as AuthRequest).subscribe();
  }
}
