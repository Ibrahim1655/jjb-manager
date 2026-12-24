import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MemberRequest, MemberResponse } from '../models/member.model';

@Injectable({
  providedIn: 'root',
})
export class MemberService {
  private readonly url = 'http://localhost:8080/api/members';

  private http = inject(HttpClient);

  getAll(): Observable<MemberResponse[]> {
    return this.http.get<MemberResponse[]>(this.url);
  }

  create(data: MemberRequest): Observable<MemberResponse> {
    return this.http.post<MemberResponse>(this.url, data);
  }
}
