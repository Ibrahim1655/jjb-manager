import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';

import {BookingRequest, BookingResponse} from '../models/booking.model';
import {Observable} from 'rxjs';


@Injectable({
  providedIn: 'root',
})
export class BookingService {

  private readonly url = `http://localhost:8080/api`


  private http = inject(HttpClient);

  book(courseId:number,data:BookingRequest):Observable<BookingResponse>{
    return this.http.post<BookingResponse>(`${this.url}/courses/${courseId}/bookings`,data)
  }

  cancel(bookingId:number):Observable<BookingResponse>{
    return this.http.post<BookingResponse>(`${this.url}/bookings/${bookingId}/cancel`,null)
  }

}
