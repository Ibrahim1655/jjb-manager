import { Component, inject } from '@angular/core';
import { MemberService } from '../../../core/services/member-service';
import { toSignal } from '@angular/core/rxjs-interop';
import { MemberForm } from '../member-form/member-form';

@Component({
  selector: 'app-member-list',
  imports: [MemberForm],
  templateUrl: './member-list.html',
  styleUrl: './member-list.scss',
})
export class MemberList {
  private memberService = inject(MemberService);
  members = toSignal(this.memberService.getAll(), { initialValue: [] });
}
