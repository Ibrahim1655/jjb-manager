import { Component, inject } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { MatFormField, MatFormFieldModule } from '@angular/material/form-field';
import { Belt, MemberResponse } from '../../../core/models/member.model';
import { MemberService } from '../../../core/services/member-service';

@Component({
  selector: 'app-member-form',
  imports: [ReactiveFormsModule, MatFormFieldModule],
  templateUrl: './member-form.html',
  styleUrl: './member-form.scss',
})
export class MemberForm {
  memberService = inject(MemberService);

  memberForm = new FormGroup({
    firstName: new FormControl('', { nonNullable: true }),
    lastName: new FormControl('', { nonNullable: true }),
    email: new FormControl('', { nonNullable: true }),
    belt: new FormControl<Belt>('WHITE', { nonNullable: true }),
  });

  onSubmit() {
    this.memberService.create(this.memberForm.getRawValue()).subscribe();
  }
}
