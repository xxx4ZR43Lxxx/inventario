import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { map, Observable } from 'rxjs';
import { Product } from '../models/product';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private url = 'http://localhost:8080';
  constructor(private http: HttpClient) { }
  
  findAll():Observable<Product[]> {
    return this.http.get(this.url).pipe(
      map(response => response as Product[])
    );
  }
}
