package dev.surefold.kimney.compiler.runners

import org.jetbrains.kotlin.test.FirParser
import org.jetbrains.kotlin.test.builders.NonGroupingStageTestConfigurationBuilder
import org.jetbrains.kotlin.test.runners.codegen.AbstractJvmBlackBoxCodegenTestBase

// The compiler test framework's names, kept here so a rename in a new Kotlin is one file to change.

typealias KimneyConfigurationBuilder = NonGroupingStageTestConfigurationBuilder

abstract class KimneyBlackBoxTestBase : AbstractJvmBlackBoxCodegenTestBase(FirParser.LightTree)
