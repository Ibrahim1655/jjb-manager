import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import { CourseRequest, CourseResponse} from '../models/course.model';

@Injectable({
  providedIn: 'root',
})
export class CourseService {

  private readonly url = "http://localhost:8080/api/courses"

  private http = inject(HttpClient);


  getAll():Observable<CourseResponse[]>{
    return this.http.get<CourseResponse[]>(this.url)
  }

  getById(id:number):Observable<CourseResponse>{
    return this.http.get<CourseResponse>(`${this.url}/${id}`)
  }

  create(data:CourseRequest):Observable<CourseResponse>{
    return this.http.post<CourseResponse>(this.url,data)
  }


}
