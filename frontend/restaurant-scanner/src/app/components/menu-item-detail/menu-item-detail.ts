import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { MenuItem, MenuService } from '../../services/menu';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-menu-item-detail',
  imports: [ CommonModule ],
  templateUrl: './menu-item-detail.html',
  styleUrl: './menu-item-detail.css',
})
export class MenuItemDetailComponent implements OnInit {

   item: MenuItem | null = null;

  constructor(private route: ActivatedRoute, private menuService: MenuService) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.menuService.getMenuItemByQr(id).subscribe({
        next: (item) => this.item = item,
        error: (err) => console.error('Item not found', err)
      });
    }
  }


}
