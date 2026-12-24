import { Routes } from '@angular/router';
import { MemberList } from './features/members/member-list/member-list';
import { CoursesList } from './features/courses/courses/courses-list';

export const routes: Routes = [
  { path: 'members', component: MemberList },
  { path: 'courses', component: CoursesList },
];
