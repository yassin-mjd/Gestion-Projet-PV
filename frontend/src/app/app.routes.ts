import { Routes } from '@angular/router';
import { Login } from './login';
import { ClientView } from './client';
import { AdminView } from './admin';
import { ChefView } from './chef';
import { TechnicienView } from './technicien';

export const routes: Routes = [
  { path: '', component: Login },
  { path: 'client', component: ClientView },
  { path: 'admin', component: AdminView },
  { path: 'chef', component: ChefView },
  { path: 'technicien', component: TechnicienView }
];
