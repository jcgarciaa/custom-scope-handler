package org.wso2.sample.oauth2.scope.handler;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.wso2.carbon.identity.oauth2.IdentityOAuth2Exception;
import org.wso2.carbon.identity.oauth2.token.OAuthTokenReqMessageContext;
import org.wso2.carbon.identity.oauth2.validators.OAuth2ScopeHandler;

public class CustomScopeHandler extends OAuth2ScopeHandler {

    private static final Log log = LogFactory.getLog(CustomScopeHandler.class);

    @Override
    public boolean validateScope(OAuthTokenReqMessageContext tokReqMsgCtx) throws IdentityOAuth2Exception {
        log.debug("CustomScopeHandler is validating the scopes: " + ArrayUtils.toString(tokReqMsgCtx.getScope()));
        // insert logic here
        return true;
    }

    @Override
    public boolean canHandle(OAuthTokenReqMessageContext tokReqMsgCtx) {
        if (!ArrayUtils.isEmpty(tokReqMsgCtx.getScope())) {
            log.debug("CustomScopeHandler can handle the request");
            return true;
        }
        return false;
    }

}