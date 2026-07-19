import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ChatInstance } from './chat-instance';

describe('ChatInstance', () => {
  let component: ChatInstance;
  let fixture: ComponentFixture<ChatInstance>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ChatInstance]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ChatInstance);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
