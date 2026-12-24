export type BookingStatus = 'CONFIRMED' | 'CANCELLED';

export interface BookingResponse {
  id: number;
  memberId: number;
  memberFirstName: string;
  memberLastName: string;
  courseId: number;
  courseTitle: string;
  courseStartAt: string;
  status: BookingStatus;
  createdAt: string;
}

export interface BookingRequest {
  memberId: number;
}
