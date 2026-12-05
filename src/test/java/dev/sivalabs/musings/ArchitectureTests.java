package dev.sivalabs.musings;

import static com.tngtech.archunit.core.domain.JavaModifier.*;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import com.enofex.taikai.Taikai;
import com.enofex.taikai.core.ClassCriteria;
import com.enofex.taikai.core.TaikaiRule;
import com.enofex.taikai.java.ImportsConfigurer;
import java.util.List;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;

@Order(1)
class ArchitectureTests {
    private static final String BASE_PACKAGE = ArchitectureTests.class.getPackageName();

    @Test
    void shouldFulfillConstraints() {
        var entityClassesShouldBePackagePrivate = classes()
                .that()
                .haveSimpleNameEndingWith("Entity")
                .and()
                .doNotHaveSimpleName("BaseEntity")
                .should()
                .notBePublic()
                .because("Entity classes should be package-private");

        Taikai.builder()
                .namespace(BASE_PACKAGE)
                .java(java -> java.noUsageOfDeprecatedAPIs()
                        .methodsShouldNotDeclareGenericExceptions()
                        .utilityClassesShouldBeFinalAndHavePrivateConstructor()
                        .imports(ImportsConfigurer::shouldHaveNoCycles)
                        .naming(naming -> naming.fieldsShouldNotMatch(".*(List|Set|Map)$")
                                .constantsShouldFollowConventions(List.of("log"))
                                .interfacesShouldNotHavePrefixI()))
                .logging(logging ->
                        logging.loggersShouldFollowConventions(Logger.class, "log", List.of(PRIVATE, STATIC, FINAL)))
                .test(test ->
                        test.junit(junit -> junit.classesShouldBePackagePrivate(ClassCriteria.nameMatching(".*Test(s)"))
                                .classesShouldNotBeAnnotatedWithDisabled()
                                .methodsShouldNotBeAnnotatedWithDisabled()))
                .spring(spring -> spring.noAutowiredFields()
                        .boot(boot -> boot.applicationClassShouldResideInPackage(BASE_PACKAGE))
                        .configurations(c -> c.namesShouldMatch(".+Config"))
                        .controllers(controllers -> controllers
                                .namesShouldEndWithController()
                                .shouldNotDependOnOtherControllers()
                                .shouldBePackagePrivate())
                        .services(services -> services.shouldBeAnnotatedWithService()
                                .shouldNotDependOnControllers()
                                .namesShouldEndWithService())
                        .repositories(repositories -> repositories
                                .shouldBePackagePrivate()
                                .shouldNotDependOnServices()
                                .namesShouldEndWithRepository())
                        .transactional(txn -> txn.methodsShouldBePublic().shouldNotBeUsedInControllers()))
                .addRule(TaikaiRule.of(entityClassesShouldBePackagePrivate))
                .build()
                .checkAll();
    }
}
