package africa.estore.markethub.Service;
import africa.estore.markethub.dto.request.CreateTransactionRequest;
import africa.estore.markethub.dto.response.TransactionResponse;
import africa.estore.markethub.Exception.ResourceNotFoundException;
import africa.estore.markethub.Exception.WalletNotFoundException;
import africa.estore.markethub.model.Transaction;
import africa.estore.markethub.model.Wallet;

import java.util.List;

public interface TransactionService {
    List<TransactionResponse> getTransactionsBy(String walletId, int page, int size);

    Transaction createTransaction(CreateTransactionRequest transactionRequest, Wallet wallet) throws WalletNotFoundException;
    Transaction getTransactionBy(String reference) throws ResourceNotFoundException;

    void save(Transaction transaction);
}
