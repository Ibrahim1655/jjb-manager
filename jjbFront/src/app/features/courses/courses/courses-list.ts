import { Component, inject } from '@angular/core';
import { CourseService } from '../../../core/services/course-service';
import { toSignal } from '@angular/core/rxjs-interop';
import { CommonModule, DatePipe } from '@angular/common';

@Component({
  selector: 'app-courses',
  imports: [DatePipe],
  templateUrl: './courses-list.html',
  styleUrl: './courses-list.scss',
})
export class CoursesList {
  private courseService = inject(CourseService);

  courses = toSignal(this.courseService.getAll(), { initialValue: [] });
}
