export type Belt = 'WHITE' | 'BLUE' | 'PURPLE' | 'BROWN' | 'BLACK';

export interface MemberResponse {
  id: number;
  firstName: string;
  lastName: string;
  email: string;
  belt: Belt;
}

export interface MemberRequest {
  firstName: string;
  lastName: string;
  email: string;
  belt: Belt;
}
