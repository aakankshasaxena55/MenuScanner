import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface MenuItem {
  id: number;
  name: string;
  description: string;
  price: number;
  categoryName: string;
}

@Injectable({
  providedIn: 'root',
})
export class MenuService {
  
  private apiUrl = 'http://localhost:8080/api/menu'; // Spring Boot backend

  constructor(private http: HttpClient) {}

  getMenuItems(): Observable<MenuItem[]> {
    return this.http.get<MenuItem[]>(this.apiUrl);
  }

  addMenuItem(item: MenuItem): Observable<MenuItem> {
    return this.http.post<MenuItem>(this.apiUrl, item);
  }

  deleteMenuItem(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
  getMenuItemByQr(qrCode: string): Observable<MenuItem> {
  return this.http.get<MenuItem>(`/api/menu/item/${qrCode}`);
}

}
