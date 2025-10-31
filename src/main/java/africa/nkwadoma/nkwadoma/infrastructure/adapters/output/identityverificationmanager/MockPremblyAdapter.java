package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.identityverificationmanager;

import africa.nkwadoma.nkwadoma.application.ports.output.identity.IdentityVerificationOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.identity.UserIdentityOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.identity.IdentityVerification;
import africa.nkwadoma.nkwadoma.domain.model.identity.UserIdentity;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.data.response.premblyresponses.PremblyBvnResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.data.response.premblyresponses.PremblyNinResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.data.response.premblyresponses.PremblyResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.identityverificationmanager.mockVerification.VerificationMockData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"local","systest", "dev", "uat"})
@Service
@Slf4j
@RequiredArgsConstructor
public class MockPremblyAdapter implements IdentityVerificationOutputPort {
    private final UserIdentityOutputPort userIdentityOutputPort;

    @Override
    public PremblyResponse verifyIdentity(IdentityVerification identityVerification) throws MeedlException {
        return null;
    }

    @Override
    public PremblyResponse verifyLiveliness(IdentityVerification identityVerification) {
        return null;
    }

    @Override
    public PremblyResponse verifyBvn(IdentityVerification identityVerification) throws MeedlException {
        return null;
    }

    @Override
    public PremblyBvnResponse verifyBvnLikeness(IdentityVerification identityVerification) throws MeedlException {
        log.info("Verify bvn likeness for mock data called.");
        log.info("Bvn is for testing bvn: {}", identityVerification.getDecryptedNin());
        return VerificationMockData.createPremblyBvnTestResponse(identityVerification.getUserVerifying().getFirstName());
    }

    @Override
    public PremblyResponse verifyNin(IdentityVerification identityVerification) throws MeedlException {
        return null;
    }

    @Override
    public PremblyNinResponse verifyNinLikeness(IdentityVerification identityVerification) throws MeedlException {
        log.info("Verify Nin likeness for mock data");
        log.info("Nin is for testing nin: {}", identityVerification.getDecryptedNin());

        return VerificationMockData.createPremblyNinTestResponse(identityVerification.getUserVerifying().getFirstName());
    }
}
