import { Platform } from 'react-native';
import { requireOptionalNativeModule } from 'expo';

type SigningInfo = { getSigningSha1(): string[] };

const native = Platform.OS === 'android' ? requireOptionalNativeModule<SigningInfo>('SigningInfo') : null;

/** SHA-1 fingerprints of the certificates this app copy is signed with (Android only; [] if unavailable). */
export function getSigningSha1(): string[] {
  try {
    return native?.getSigningSha1() ?? [];
  } catch {
    return [];
  }
}
