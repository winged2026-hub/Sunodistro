import { Artist } from "./artist.model";

export class Track {
  id?: number;
  trackTitle?: string;
  audioFileUrl?: string;
  // ✅ ADD THIS
  audioFile?: File;
  duration?: number; // seconds
  version?: string;
  upc?: string;
  isrc?: string;
  featuring?: Artist[];
  author?: Artist[];
  composers?: Artist[];
  producer?: string;
  publisher?: string;
  explicitLyrics?: boolean;
  genre?: string;
  musicMood?: string;
  language?: string;
  // Avoid circular nesting (optional)
  releaseId?: number;
}