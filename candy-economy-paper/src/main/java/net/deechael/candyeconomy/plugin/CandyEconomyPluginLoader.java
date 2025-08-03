package net.deechael.candyeconomy.plugin;

import io.papermc.paper.plugin.loader.PluginClasspathBuilder;
import io.papermc.paper.plugin.loader.PluginLoader;
import io.papermc.paper.plugin.loader.library.impl.MavenLibraryResolver;
import org.bukkit.Bukkit;
import org.eclipse.aether.artifact.DefaultArtifact;
import org.eclipse.aether.graph.Dependency;
import org.eclipse.aether.repository.RemoteRepository;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@SuppressWarnings("UnstableApiUsage")
public class CandyEconomyPluginLoader implements PluginLoader {

    private final static List<String> LIBRARIES = List.of(
            // kotlin stdlib
            "org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.1.20",
            // tasks
            "org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.10.2",
            "dev.inmo:krontab-jvm:2.7.2",
            // serialization
            "org.jetbrains.kotlinx:kotlinx-serialization-core:1.8.1",
            "org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1",
            "net.peanuuutz.tomlkt:tomlkt-jvm:0.4.0",
            // adventure extension
            "plutoproject.adventurekt:core:2.1.2",
            // database
            "org.jetbrains.exposed:exposed-core:0.61.0",
            "org.jetbrains.exposed:exposed-jdbc:0.61.0",
            "org.jetbrains.exposed:exposed-dao:0.61.0",
            "org.jetbrains.exposed:exposed-java-time:0.61.0",
            "org.jetbrains.exposed:exposed-json:0.61.0",
            "com.zaxxer:HikariCP:6.3.0",
            "com.h2database:h2:2.3.232",
            "com.mysql:mysql-connector-j:9.4.0",
            "org.mariadb.jdbc:mariadb-java-client:3.5.3",
            "org.postgresql:postgresql:42.7.7",
            "org.mongodb:mongodb-driver-kotlin-coroutine:5.5.1",
            "org.mongodb:bson-kotlinx:5.5.1",
            // cache
            "com.github.ben-manes.caffeine:caffeine:3.2.2",
            "com.sksamuel.aedile:aedile-core:3.0.0",
            // paper
            "com.github.shynixn.mccoroutine:mccoroutine-bukkit-api:2.22.0",
            "com.github.shynixn.mccoroutine:mccoroutine-bukkit-core:2.22.0"
    );

    @Override
    public void classloader(@NotNull PluginClasspathBuilder classpathBuilder) {
        MavenLibraryResolver resolver = new MavenLibraryResolver();
        resolver.addRepository(
                new RemoteRepository.Builder(
                        "central",
                        "default",
                        MavenLibraryResolver.MAVEN_CENTRAL_DEFAULT_MIRROR
                ).build()
        );
        resolver.addRepository(
                new RemoteRepository.Builder(
                        "plutoproject",
                        "default",
                        "https://maven.nostal.ink/repository/maven-public"
                ).build()
        );
        for (String dependency : LIBRARIES) {
            resolver.addDependency(
                    new Dependency(
                            new DefaultArtifact(dependency),
                            null
                    )
            );
        }
        classpathBuilder.addLibrary(resolver);
    }

}
