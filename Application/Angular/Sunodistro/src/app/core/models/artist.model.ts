import { ArtistLink } from "./artistLink.model";

export class Artist {
  id?: number;
  imageUrl?: string;
  name?: string;
  email?: string;
  links?: ArtistLink[];
  createdAt?: string; // ISO datetime
  updatedAt?: string;
  active?: boolean;
  // Avoid sending full user object unless needed
  userId?: number;
}