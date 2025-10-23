import { Component, OnInit, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Products } from './components/products';
import {Product} from './models/product';
import { Form } from './components/form';
import Swal from 'sweetalert2';
import { ProductService } from './services/product';


@Component({
  selector: 'app-root',
  imports: [ Products, Form ],
  templateUrl: './app.html',
  styleUrl: './app.css'
})




export class App implements OnInit {
  products: Product[] = [];
  countId = signal(1);
  productSelected: Product = {id: 0, name: '', price: 0, description: ''};

  constructor(private service: ProductService) { }

  ngOnInit(): void {
    
    this.service.findAll().subscribe(products => this.products = products);

    
    /*
    this.products = [
      
      {
        id: 1,
        name: 'Product 1',
        price: 100,
        description: '[+]Product 1 description'

      },
      {
        id:2,
        name: 'Product 2',
        price: 200,
        description: '[+]Product 2 description'

      }
        
    ]
      */
    

  }

  addProduct(product: Product): void {
    if(product.id > 0){
      this.products = this.products.map(p => p.id === product.id ? product : p);

      Swal.fire({
    title: "Producto Actualizado",
    text: "Producto Actualizado correctamente",
    icon: "success"
    });
     
  
    }

    else{
      this.products = [...this.products, { ...product, id: this.countId() }];
      this.countId.set(this.countId() + 1);
      


     Swal.fire({
    title: "Producto Creado",
    text: "Producto Creado correctamente",
    icon: "success"
    });
  }

   
  }

  onUpdateProduct(updatedProduct: Product): void {
    this.productSelected = {... updatedProduct};
    
  }

  onDeleteProduct(productId: number): void {
    

    Swal.fire({
        title: "¿Estas seguro?",
        text: "No podrás revertir esto!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#3085d6",
        cancelButtonColor: "#d33",
        confirmButtonText: "Sí, eliminarlo!"
      }).then((result) => {
        if (result.isConfirmed) {
          this.products = this.products.filter(p => p.id !== productId);

          Swal.fire({
            title: "Eliminado!",
            text: "Tu archivo ha sido eliminado.",
            icon: "success"
          });
        }
      });

  }

}
