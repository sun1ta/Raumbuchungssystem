import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Booking {
  id: number;
  title: string;
  date: string;
  startTime: string;
  endTime: string;
  participants: number;
  room: {
    id: number;
    name?: string;
  };
  user: {
    id: number;
  };
}


export interface BookingRequest {
  title: string;
  room: { id: number };
  user: { id: number };
  date: string;
  startTime: string;
  endTime: string;
  participants: number;
}

@Injectable({
  providedIn: 'root'
})
export class BookingService {

  private apiUrl = 'http://localhost:8080/api/bookings';

  constructor(private http: HttpClient) { }

  getBookings(): Observable<Booking[]> {
    return this.http.get<Booking[]>(this.apiUrl);
  }

  getMyBookings(userId: number) {
    return this.http.get<Booking[]>(
      `http://localhost:8080/api/bookings/my?userId=${userId}`
    );
  }

  createBooking(booking: BookingRequest): Observable<any> {
    return this.http.post(this.apiUrl, booking);
  }


  updateBooking(id: number, booking: any) {
    return this.http.put(
      `http://localhost:8080/api/bookings/${id}`,
      booking
    );
  }


  deleteBooking(id: number) {
    return this.http.delete(
      `http://localhost:8080/api/bookings/${id}`
    );
  }

}