import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MenuItem, MenuService } from '../../services/menu';

@Component({
  selector: 'app-menu-list',
  imports: [CommonModule],
  templateUrl: './menu-list.html',
  styleUrl: './menu-list.css',
})
export class MenuListComponent implements OnInit {

  menuItems: MenuItem[] = [];

  constructor(private menuService: MenuService) {}

  ngOnInit(): void {
    this.menuService.getMenuItems().subscribe(data => {
      this.menuItems = data;
    });
  }

  // Group items by category
  getItemsByCategory(categoryName: string): MenuItem[] {
    return this.menuItems.filter(item => item.categoryName === categoryName);
  }

  getCategories(): string[] {
    return [...new Set(this.menuItems.map(item => item.categoryName))];
  }

}
