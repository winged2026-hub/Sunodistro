// import { BehaviorSubject } from "rxjs";
// import { Organization } from "../core/shared/models/Organization.model";
// import { Injectable } from "@angular/core";
// import { Store } from "../core/shared/models/Store.model";
// import { ProductCategory } from "../core/shared/models/ProductCategory.model";
// import { Product } from "../core/shared/models/Product.model";
// import { Tax } from "../core/shared/models/Tax.model";
// import { User } from "../core/shared/models/User.model";
// import { Inventory } from "../core/shared/models/Inventory.model";
// import { Invoice } from "../core/shared/models/Invoice.model";
// import { ApiService } from "../core/service/api.service";

// @Injectable({
//     providedIn: 'root'
// })
// export class apiEngine {
//     // ORGANIZATION
//     // private organizationSubject = new BehaviorSubject<Organization | null>(null);
//     // organization$ = this.organizationSubject.asObservable();
//     // // USERS
//     // private allUsersSubject = new BehaviorSubject<User[] | null>(null);
//     // allUsers$ = this.allUsersSubject.asObservable();
//     // // STORES
//     // private allStoresSubject = new BehaviorSubject<Store[] | null>(null);
//     // allStores$ = this.allStoresSubject.asObservable();
//     // // TAXES
//     // private allTaxesSubject = new BehaviorSubject<Tax[] | null>(null);
//     // allTaxes$ = this.allTaxesSubject.asObservable();
//     // // PRODUCT CATEGORIES
//     // private allProductCategoriesSubject = new BehaviorSubject<ProductCategory[] | null>(null);
//     // allProductCategories$ = this.allProductCategoriesSubject.asObservable();
//     // // PRODUCT
//     // private allProductsSubject = new BehaviorSubject<Product[] | null>(null);
//     // allProducts$ = this.allProductsSubject.asObservable();
//     // // INVENTORY
//     // private allInventorySubject = new BehaviorSubject<Inventory[] | null>(null);
//     // allInventory$ = this.allInventorySubject.asObservable();
//     // // INVOICES
//     // private allInvoicesSubject = new BehaviorSubject<Invoice[] | null>(null);
//     // allInvoices$ = this.allInvoicesSubject.asObservable();


//     // constructor(private apiService: ApiService) { }



//     // // ORGANIZATION
//     // loadOrganization(id: number) {
//     //     this.apiService.getOrganization(id).subscribe({
//     //         next: (org: Organization) => {
//     //             this.organizationSubject.next(org);
//     //             // console.log(org);
//     //             this.loadAllStores(org.id);
//     //             this.loadAllProductCategoriesByOrg(org.id);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // USERS
//     // loadAllUsersByOrg(organizationId: number) {
//     //     this.apiService.getAllUsersByOrg(organizationId).subscribe({
//     //         next: (users: User[]) => {
//     //             this.allUsersSubject.next(users);
//     //             console.log(users);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // STORES
//     // loadAllStores(organizationId: number) {
//     //     this.apiService.getAllStores(organizationId).subscribe({
//     //         next: (stores: Store[]) => {
//     //             this.allStoresSubject.next(stores);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // TAXES
//     // loadAllTaxesByOrg(orgId: number) {
//     //     this.apiService.getAllTaxesByOrg(orgId).subscribe({
//     //         next: (taxes: Tax[]) => {
//     //             this.allTaxesSubject.next(taxes);
//     //             console.log(taxes);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // PRODUCT CATEGORIES
//     // loadAllProductCategoriesByOrg(organizationId: number) {
//     //     this.apiService.getAllProductCategoriesByOrg(organizationId).subscribe({
//     //         next: (categories: ProductCategory[]) => {
//     //             this.allProductCategoriesSubject.next(categories);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // PRODUCT
//     // loadAllProductsByOrg(organizationId: number) {
//     //     this.apiService.getAllProductsByOrg(organizationId).subscribe({
//     //         next: (products: Product[]) => {
//     //             this.allProductsSubject.next(products);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // INVENTORY
//     // loadAllInventoryByStore(organizationId: number, storeId: number) {
//     //     this.apiService.getAllInventoryByStore(organizationId, storeId).subscribe({
//     //         next: (inventoryList: Inventory[]) => {
//     //             this.allInventorySubject.next(inventoryList);
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }

//     // // INVOICES
//     // loadAllInvoices(organizationId: number,) {
//     //     this.apiService.getAllInvoicesByOrg(organizationId).subscribe({
//     //         next: (invoices: Invoice[]) => {
//     //             this.allInvoicesSubject.next(invoices);
//     //             console.log(invoices);
                
//     //         },
//     //         error: (err) => console.error(err)
//     //     });
//     // }



//     // // OTHER GLOBAL METHODS
//     // formatDate(date: any): string {
//     //     if (!date) return '';
//     //     const d = new Date(date);

//     //     const day = String(d.getDate()).padStart(2, '0');
//     //     const month = String(d.getMonth() + 1).padStart(2, '0');
//     //     const year = d.getFullYear();

//     //     let hours = d.getHours();
//     //     const minutes = String(d.getMinutes()).padStart(2, '0');

//     //     const ampm = hours >= 12 ? 'pm' : 'am';
//     //     hours = hours % 12;
//     //     hours = hours ? hours : 12;

//     //     return `${day}/${month}/${year} ${hours}:${minutes} ${ampm}`.toLowerCase();
//     // }
// }