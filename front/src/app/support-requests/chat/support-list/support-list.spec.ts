import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SupportList } from './support-list';

describe('SupportList', () => {
  let component: SupportList;
  let fixture: ComponentFixture<SupportList>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SupportList]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SupportList);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
