package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletBankDetailOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.wallet.WalletBankDetailMapper;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet.WalletBankDetailEntity;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.wallet.WalletBankDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class WalletBankDetailAdapter implements WalletBankDetailOutputPort{


    @Autowired
    private WalletBankDetailMapper walletBankDetailMapper;
    @Autowired
    private WalletBankDetailRepository walletBankDetailRepository;


    @Override
    public WalletBankDetail save(WalletBankDetail walletBankDetail) throws MeedlException {
        MeedlValidator.validateObjectInstance(walletBankDetail,"Wallet bank detail cannot be empty");
        MeedlValidator.validateObjectInstance(walletBankDetail.getWallet(),"Wallet cannot be empty");
        MeedlValidator.validateObjectInstance(walletBankDetail.getBankDetail(),"Bank detail cannot be empty");

        WalletBankDetailEntity walletBankDetailEntity = walletBankDetailMapper.toWalletBankDetailEntity(walletBankDetail);
        walletBankDetailEntity = walletBankDetailRepository.save(walletBankDetailEntity);
        return walletBankDetailMapper.toWalletBankDetail(walletBankDetailEntity);
    }

    @Override
    public void deleteById(String id) throws MeedlException {
        MeedlValidator.validateUUID(id,"Wallet bank detail id cannot be empty or invalid");
        walletBankDetailRepository.deleteById(id);
    }

    @Override
    public boolean checkIfBankDetailHasBeenLinkedToWalletPreviously(String walletId, String bankName, String accountNumber) throws MeedlException {
//        MeedlValidator.validateUUID(walletId,"Wallet id cannot be empty or invalid");
        MeedlValidator.validateAccountNumber(accountNumber,"Account number cannot be empty");
        MeedlValidator.validateObjectInstance(bankName,"Bank name cannot be empty");
        return walletBankDetailRepository.checkIfBankDetailHasBeenLinkedToWalletPreviously(walletId,bankName,accountNumber);
    }
}
