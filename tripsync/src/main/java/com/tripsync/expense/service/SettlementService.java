package com.tripsync.expense.service;

import com.tripsync.expense.dto.CreateSettlementRequest;
import com.tripsync.expense.entity.Settlement;
import com.tripsync.expense.repository.SettlementRepository;
import com.tripsync.trip.entity.Trip;
import com.tripsync.trip.repository.TripMemberRepository;
import com.tripsync.trip.repository.TripRepository;
import com.tripsync.user.entity.User;
import com.tripsync.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SettlementService {
    private final SettlementRepository settlementRepository;
    private final TripRepository tripRepository;
    private final TripMemberRepository tripMemberRepository;
    private final UserRepository userRepository;

    @Transactional
    public Settlement createSettlement(
            Long tripId,
            Long payerId,
            CreateSettlementRequest request
    ){
        if(payerId.equals(request.payeeId())){
            throw new IllegalArgumentException("Payer and payee cant be same user");
        }

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(()->
                        new IllegalArgumentException("Trip not found"));

        if(!tripMemberRepository.existsByTripIdAndUserId(tripId,payerId)){
            throw new IllegalArgumentException("payer is not member of trip");
        }

        if(!tripMemberRepository.existsByTripIdAndUserId(tripId, request.payeeId())){
            throw new IllegalArgumentException("PAyee is not member of trip");
        }

        User payer = userRepository.findById(payerId)
                .orElseThrow(()->
                        new IllegalArgumentException("Payer not found"));

        User payee = userRepository.findById(request.payeeId())
                .orElseThrow(()->
                        new IllegalArgumentException("Payee not found"));


        Settlement settlement = new Settlement();
        settlement.setTrip(trip);
        settlement.setPayee(payee);
        settlement.setPayer(payer);
        settlement.setAmount(request.amount());
        settlement.setNote(request.notes());

        return settlementRepository.save(settlement);
    }
}
