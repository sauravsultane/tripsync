package com.tripsync.invitation.entity;


import com.tripsync.trip.entity.Trip;
import com.tripsync.trip.entity.TripMemberRole;
import com.tripsync.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="invitation")
public class TripInvitation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="trip_id", nullable = false)
    private Trip trip;

    @Column(name="inviteeEmail" ,nullable = false,length = 100)
    private String inviteeEmail;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="invited_by_id", nullable = false)
    private User invitedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TripMemberRole proposedRole = TripMemberRole.VIEWER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length=20)
    private InvitationStatus status = InvitationStatus.PENDING;

    @Column(name = "expaires_at" , nullable = false)
    private LocalDateTime expiresAt;
}
