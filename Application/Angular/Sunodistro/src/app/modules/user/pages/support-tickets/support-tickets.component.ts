import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormsModule,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import { SupportTicketService } from '../../../../core/services/support-ticket.service';
import { WebsocketService } from '../../../../core/services/websocket.service';
import { AuthService } from '../../../../core/services/auth.service';

@Component({
  selector: 'app-support-tickets',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule
  ],
  templateUrl: './support-tickets.component.html',
  styleUrl: './support-tickets.component.css'
})
export class SupportTicketsComponent implements OnInit {

  // =========================================
  // DATA
  // =========================================

  allTickets: any[] = [];

  filteredTickets: any[] = [];

  messages: any[] = [];

  selectedTicket: any = null;

  // =========================================
  // UI
  // =========================================

  loading = false;

  showCreateModal = false;

  viewMode: 'grid' | 'table' = 'grid';

  activeFilter: string = 'ALL';

  searchText: string = '';

  statusFilter: string = '';

  priorityFilter: string = '';

  // =========================================
  // USER
  // =========================================
  user: any = null;
  userId: number = 0;

  isAdmin = false;

  // =========================================
  // FORM
  // =========================================

  createForm: any;

  replyMessage = '';

  // =========================================
  // CONSTRUCTOR
  // =========================================

  constructor(
    private fb: FormBuilder,

    private supportService: SupportTicketService,

    private websocketService: WebsocketService,

    private authService: AuthService
  ) { }

  // =========================================
  // INIT
  // =========================================

  ngOnInit(): void {

    this.initializeUser();

    this.initializeForm();

    this.connectWebsocket();

    this.getUserTickets();
    this.listenRealtimeEvents();
  }

  // =========================================
  // INITIALIZE USER
  // =========================================

  initializeUser() {

    this.user = this.authService.getUser();

    console.log(
      'CURRENT USER:',
      this.user
    );

    // =====================================
    // SAFETY CHECK
    // =====================================

    if (!this.user) {

      console.error(
        'User not found'
      );

      return;
    }

    // =====================================
    // USER ID
    // =====================================

    this.userId =

      this.user?.id ||

      this.user?.data?.id ||

      0;

    // =====================================
    // ROLE
    // =====================================

    const role =

      this.user?.role ||

      this.user?.data?.role ||

      '';

    this.isAdmin =
      role === 'ADMIN';

    console.log(
      'USER ID:',
      this.userId
    );

    console.log(
      'IS ADMIN:',
      this.isAdmin
    );
  }


  // =========================================
  // GET USER TICKETS
  // =========================================

  getUserTickets() {

    if (!this.userId) {
      return;
    }

    this.loading = true;

    const request =

      this.isAdmin

        ? this.supportService.getAllTickets()

        : this.supportService.getUserTickets(
          this.userId
        );

    request.subscribe({

      next: (res: any) => {

        console.log(
          'TICKETS:',
          res
        );

        this.allTickets =

          res?.data ||

          res ||

          [];

        this.applyFilters();

        this.loading = false;
      },

      error: (err: any) => {

        console.error(err);

        this.loading = false;
      }
    });
  }

  // =========================================
  // FORM
  // =========================================

  initializeForm() {

    this.createForm = this.fb.group({

      category: [
        '',
        Validators.required
      ],

      subject: [
        '',
        Validators.required
      ],

      description: [
        '',
        Validators.required
      ],

      priority: ['MEDIUM']
    });
  }

  // =========================================
  // WEBSOCKET
  // =========================================

  connectWebsocket() {

    this.websocketService.connect(
      this.userId
    );
  }

  listenRealtimeEvents() {

    // =====================================
    // LIVE REPLY
    // =====================================

    this.websocketService
      .ticketReplySubject
      .subscribe((message: any) => {

        if (
          this.selectedTicket &&
          message.ticketId ===
          this.selectedTicket.id
        ) {

          this.messages.push(message);
        }
      });

    // =====================================
    // LIVE STATUS
    // =====================================

    this.websocketService
      .ticketStatusSubject
      .subscribe((ticket: any) => {

        const index =
          this.allTickets.findIndex(
            x => x.id === ticket.id
          );

        if (index !== -1) {

          this.allTickets[index] = ticket;

          this.applyFilters();
        }

        if (
          this.selectedTicket &&
          this.selectedTicket.id === ticket.id
        ) {

          this.selectedTicket = ticket;
        }
      });

    // =====================================
    // ADMIN LIVE NEW TICKET
    // =====================================

    this.websocketService
      .adminNewTicketSubject
      .subscribe((ticket: any) => {

        if (this.isAdmin) {

          this.allTickets.unshift(ticket);

          this.applyFilters();
        }
      });
  }


  // =========================================
  // SELECT TICKET
  // =========================================

  selectTicket(ticket: any) {

    this.selectedTicket = ticket;

    this.loadMessages(ticket.ticketId);
  }

  // =========================================
  // LOAD MESSAGES
  // =========================================

  loadMessages(ticketId: string) {

    this.supportService
      .getTicketMessages(ticketId)
      .subscribe({

        next: (res: any) => {

          this.messages =
            res?.data || res || [];
        },

        error: (err: any) => {

          console.error(err);
        }
      });
  }

  // =========================================
  // CREATE TICKET
  // =========================================

  createTicket() {

    if (this.createForm.invalid) {
      return;
    }

    const payload = {

      userId: this.userId,

      ...this.createForm.value
    };

    this.supportService
      .createTicket(payload)
      .subscribe({

        next: (ticket: any) => {

          this.allTickets.unshift(ticket);

          this.applyFilters();

          this.showCreateModal = false;

          this.createForm.reset({

            priority: 'MEDIUM'
          });

          this.selectTicket(ticket);
        },

        error: (err: any) => {

          console.error(err);

          alert('Failed to create ticket');
        }
      });
  }

  // =========================================
  // SEND REPLY
  // =========================================

  sendReply() {

    if (
      !this.replyMessage ||
      !this.selectedTicket
    ) {
      return;
    }

    const payload = {

      senderType:
        this.isAdmin
          ? 'ADMIN'
          : 'USER',

      senderId: this.userId,

      message: this.replyMessage
    };

    this.supportService
      .replyTicket(
        this.selectedTicket.ticketId,
        payload
      )
      .subscribe({

        next: () => {

          this.replyMessage = '';
        },

        error: (err: any) => {

          console.error(err);
        }
      });
  }

  // =========================================
  // UPDATE STATUS
  // =========================================

  updateStatus(status: string) {

    if (!this.selectedTicket) {
      return;
    }

    this.supportService
      .updateTicketStatus(
        this.selectedTicket.ticketId,
        status
      )
      .subscribe({

        next: (updated: any) => {

          this.selectedTicket = updated;

          const index =
            this.allTickets.findIndex(
              x => x.id === updated.id
            );

          if (index !== -1) {

            this.allTickets[index] = updated;
          }

          this.applyFilters();
        },

        error: (err: any) => {

          console.error(err);
        }
      });
  }

  // =========================================
  // ASSIGN TICKET
  // =========================================

  assignTicket() {

    if (!this.selectedTicket) {
      return;
    }

    this.supportService
      .assignTicket(
        this.selectedTicket.ticketId,
        this.userId
      )
      .subscribe({

        next: () => {

          alert('Ticket assigned');
        },

        error: (err: any) => {

          console.error(err);
        }
      });
  }

  // =========================================
  // DELETE TICKET
  // =========================================

  deleteTicket(id: number) {

    const confirmed =
      confirm('Delete this ticket?');

    if (!confirmed) {
      return;
    }

    // OPTIONAL:
    // Replace with API if available

    this.allTickets =
      this.allTickets.filter(
        t => t.id !== id
      );

    this.applyFilters();

    if (
      this.selectedTicket &&
      this.selectedTicket.id === id
    ) {

      this.selectedTicket = null;
    }
  }

  // =========================================
  // FILTER
  // =========================================

  filterTickets(type: string) {

    this.activeFilter = type;

    this.applyFilters();
  }

  // =========================================
  // APPLY FILTERS
  // =========================================

  applyFilters() {

    this.filteredTickets =
      this.allTickets.filter(ticket => {

        // STATUS FILTER
        const matchesStatusType =

          this.activeFilter === 'ALL' ||

          ticket.status === this.activeFilter;

        // SEARCH
        const matchesSearch =

          !this.searchText ||

          ticket.subject
            ?.toLowerCase()
            .includes(
              this.searchText.toLowerCase()
            );

        // PRIORITY
        const matchesPriority =

          !this.priorityFilter ||

          ticket.priority ===
          this.priorityFilter;

        // STATUS DROPDOWN
        const matchesStatus =

          !this.statusFilter ||

          ticket.status ===
          this.statusFilter;

        return (
          matchesStatusType &&
          matchesSearch &&
          matchesPriority &&
          matchesStatus
        );
      });
  }

  // =========================================
  // TOGGLE VIEW
  // =========================================

  toggleView() {

    this.viewMode =

      this.viewMode === 'grid'
        ? 'table'
        : 'grid';
  }

}