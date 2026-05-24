import { Track } from './track.model';
import { Artist } from './artist.model';

export class Release {
  id?: number;
  artwork?: string;
  releaseTitle?: string;
  aiSong?: boolean;
  tracks?: Track[];
  label?: string;
  cLine?: string;
  pLine?: string;
  parentalAdvisory?: boolean;
  lyrics?: string;
  releaseType?: ReleaseType;
  releaseDate?: string; // ISO date (YYYY-MM-DD)
  status?: string; // DRAFT / SUBMITTED / DISTRIBUTED
  createdAt?: string; // ISO datetime
  updatedAt?: string;
  artist?: Artist;
}

export enum ReleaseType {
  SINGLE = 'SINGLE',
  ALBUM = 'ALBUM',
  EP = 'EP'
}