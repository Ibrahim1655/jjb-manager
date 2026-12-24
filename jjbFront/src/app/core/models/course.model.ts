export interface CourseResponse {
  id: number;
  title: string;
  startsAt: string;
  capacity: number;
  remainingSpot: number;
}

export interface CourseRequest {
  title: string;
  startsAt: string;
  capacity: number;
}
