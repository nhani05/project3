package com.example.homestay;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

/** Enforces the 3-layer MVC rules described in docs/architecture.md. */
@AnalyzeClasses(packages = "com.example.homestay", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTests {

    @ArchTest
    static final ArchRule controllersDoNotUseRepositories = noClasses()
            .that().resideInAPackage("..controller..")
            .should().dependOnClassesThat().resideInAPackage("..repository..")
            .allowEmptyShould(true);

    @ArchTest
    static final ArchRule servicesDoNotUseControllers = noClasses()
            .that().resideInAPackage("..service..")
            .should().dependOnClassesThat().resideInAPackage("..controller..")
            .allowEmptyShould(true);

    @ArchTest
    static final ArchRule repositoriesDoNotUseUpperLayers = noClasses()
            .that().resideInAPackage("..repository..")
            .should().dependOnClassesThat().resideInAnyPackage("..service..", "..controller..")
            .allowEmptyShould(true);

    @ArchTest
    static final ArchRule commonDoesNotUseFeatures = noClasses()
            .that().resideInAPackage("com.example.homestay.common..")
            .should().dependOnClassesThat().resideInAnyPackage(
                    "..user..", "..listing..", "..availability..", "..booking..", "..payment..",
                    "..review..", "..housekeeping..", "..maintenance..", "..notification..",
                    "..storage..", "..admin..")
            .allowEmptyShould(true);
}
