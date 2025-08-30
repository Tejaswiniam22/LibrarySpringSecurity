package com.example.librarysecurity.service;

import com.example.librarysecurity.model.Reservation;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ReservationService {

    private final Map<Long, Reservation> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public List<Reservation> findAll() {
        return new ArrayList<>(store.values());
    }

    public Reservation create(Long bookId, String username) {
        Long id = idGen.getAndIncrement();
        Reservation r = new Reservation(id, bookId, username, "PENDING");
        store.put(id, r);
        return r;
    }

    public Optional<Reservation> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Reservation approve(Long id, boolean approve) {
        Reservation r = store.get(id);
        if (r != null) {
            r.setStatus(approve ? "APPROVED" : "REJECTED");
        }
        return r;
    }
}
