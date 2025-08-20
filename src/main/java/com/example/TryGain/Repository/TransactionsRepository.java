package com.example.TryGain.Repository;

import com.example.TryGain.entity.Transactions;
import org.springframework.data.repository.Repository;

interface TransactionsRepository extends Repository<Transactions, Long> {
    Transactions save(Transactions transactions);
}
