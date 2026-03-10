## Instructions
1. Build the component.
2. Place the JAR file `org.wso2.sample.oauth2.scope.handler-1.0.jar` in the `<IS_HOME>/repository/components/lib` directory.
3. Add the following configuretion to the `deplyment.toml` file:
```
[[oauth.custom_scope_handler]]
class = "org.wso2.sample.oauth2.scope.handler.CustomScopeHandler"
```
4. Restart the server.
