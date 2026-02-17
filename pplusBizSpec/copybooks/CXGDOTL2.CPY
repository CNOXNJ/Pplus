000100*& DOS 01
000200*01  APRTEMPL-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOTL2                           * PP0810
001100*                                                                *
001200*=================================================================
001300     03  NUMBER-OF-OCCURRENCES         PIC 999.
001400     03  AGT-LIST OCCURS 300 TIMES.
001500         05 COMPANY-CODE               PIC X(03).
001600         05 AGENCY-NUMBER              PIC X(06).
001700         05 AGENT-ID                   PIC X(10).
001800         05 NAME                       PIC X(80).
001900         05 AGENT-STATUS               PIC X(01).
