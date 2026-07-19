import {
  ApplicationConfig, inject,
  LOCALE_ID, provideAppInitializer,
  provideBrowserGlobalErrorListeners,
  provideZoneChangeDetection
} from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import {provideHttpClient, withInterceptors} from '@angular/common/http';
import {authInterceptor} from './account/auth-interceptor';
import {AuthService} from './account/login/auth-service';
import localeFr from '@angular/common/locales/fr'
import {registerLocaleData} from '@angular/common';

registerLocaleData(localeFr);

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    provideHttpClient(withInterceptors([authInterceptor])),
    { provide: LOCALE_ID, useValue: 'fr' },
    provideAppInitializer(() => {
      const authService = inject(AuthService);
      if (authService.getToken()) {
        return authService.loadUserFromToken();
      }
      return Promise.resolve();
    })

  ]
};
