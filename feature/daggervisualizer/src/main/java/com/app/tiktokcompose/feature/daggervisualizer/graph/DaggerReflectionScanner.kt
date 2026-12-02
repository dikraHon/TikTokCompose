package com.app.tiktokcompose.feature.daggervisualizer.graph

import javax.inject.Inject
import javax.inject.Singleton

object DaggerReflectionScanner {

    fun scan(clazz: Class<*>) {
        val injectConstructor = clazz.constructors.firstOrNull {
            it.isAnnotationPresent(Inject::class.java)
        }

        val dependencies = injectConstructor?.parameterTypes?.map { param ->
            val simpleName = param.simpleName
            when {
                simpleName.contains("Repository", ignoreCase = true) -> "repository"
                simpleName.contains("ApiService", ignoreCase = true) -> "api_service"
                simpleName.contains("UseCase", ignoreCase = true) -> "use_case"
                else -> simpleName.lowercase().removeSuffix("impl")
            }
        }?.distinct() ?: emptyList()

        val cleanName = clazz.simpleName.removeSuffix("Impl")
        val nodeId = cleanName.lowercase()

        val isSingleton = clazz.isAnnotationPresent(Singleton::class.java)
        val type = if (isSingleton) NodeType.SINGLETON_INSTANCE else NodeType.INJECTED_TARGET

        val paramNames = injectConstructor?.parameterTypes?.joinToString { it.simpleName.removeSuffix("Impl") } ?: ""
        val annotationStr = if (isSingleton) "@Singleton @Inject constructor($paramNames)" else "@Inject constructor($paramNames)"

        val codeSnippet = buildString {
            append("class ").append(clazz.simpleName).append(" @Inject constructor(")
            if (paramNames.isNotEmpty()) append("\n    private val ").append(paramNames.replaceFirstChar { it.lowercase() }).append(": ").append(paramNames)
            append("\n)")
        }

        val node = GraphNode(
            id = nodeId,
            name = cleanName,
            type = type,
            annotation = annotationStr,
            description = "Автоматически сканированная нода Dagger 2 ($cleanName)",
            detailedExplanation = "Dagger Reflection Scanner сканировал конструктор $cleanName и выявил зависимости: [${dependencies.joinToString()}].",
            generatedCodeSnippet = codeSnippet,
            dependencies = dependencies,
            isCreated = true,
            isHighlighted = true
        )

        DaggerGraphTracker.registerNode(node)
        DaggerGraphTracker.log(
            title = "Dagger Reflection: $cleanName",
            detail = "Автоматически зарегистрирована нода [$cleanName] с зависимостями: $dependencies",
            codeSnippet = codeSnippet
        )
    }
}
