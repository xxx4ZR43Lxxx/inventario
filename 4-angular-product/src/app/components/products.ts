import { Component, Input, Output } from '@angular/core';
import { Product } from '../models/product';
import { EventEmitter } from '@angular/core';

@Component({
  selector: 'table-products',
  imports: [],
  templateUrl: './products.html',
})
export class Products {

  @Input() products: Product[] = [];
  title = 'Products List';

  @Output() updateProductEvent = new EventEmitter();
  @Output() deleteProductEvent = new EventEmitter();


  onUpdate(product: Product): void {
    this.updateProductEvent.emit(product);
  }

  onDelete(productId: number): void {
    console.log('Delete product with ID:', productId);
    this.deleteProductEvent.emit(productId);
  }

}
