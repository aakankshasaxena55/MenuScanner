import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { MenuListComponent } from './components/menu-list/menu-list';
import { MenuItemDetailComponent } from './components/menu-item-detail/menu-item-detail';

export const routes: Routes = [
    { path: 'menu', component: MenuListComponent } ,
    { path: '', redirectTo: '/menu', pathMatch: 'full' },
    { path: 'menu/item/:id', component: MenuItemDetailComponent }

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})

export class AppRoutingModule { }