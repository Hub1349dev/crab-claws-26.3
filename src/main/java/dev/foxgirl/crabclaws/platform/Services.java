package dev.foxgirl.crabclaws.platform;

import dev.foxgirl.crabclaws.platform.services.IPlatformHelper;
import dev.foxgirl.crabclaws.platform.services.IRegistryHelper;
import java.util.ServiceLoader;

public class Services {
    public static final IRegistryHelper REGISTRY = load(IRegistryHelper.class);
    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

    public static <T> T load(Class<T> clazz) {
        return ServiceLoader.load(clazz, Services.class.getClassLoader())
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
    }
}
