import { Organization } from "../models/organization";

export interface RequestCreateOrganization {
    name: string;
    location: string;
}

export type RequestUpdateOrganization = RequestCreateOrganization;

export type ResponseOrganization = Organization;
