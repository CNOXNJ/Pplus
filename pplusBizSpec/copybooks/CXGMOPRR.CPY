000100*&DOS 01
000200*01  PRODUCER-PROFILE-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800* XG0710 CT07962 2006  INITIAL DEVELOPMENT -- LAYOUT USED TO     *
000900*                      RETURN PROFILE INFORMATION FOR A GIVEN    *
001000*                      AGENT.                                    *
001100*=================================================================
001200     05  REQUEST-ID                     PIC X(15).
001300     05  COMPANY-CODE                   PIC X(03).
001400     05  PRODUCER-ID                    PIC X(10).
001500     05  PRODUCER-PROFILES              PIC X(31500).
001600     05  MULTI-PROF REDEFINES
001700         PRODUCER-PROFILES.
001800         10  PRODUCER-INFO              OCCURS 500 TIMES.
001900             15  PRODUCER-PROFILE       PIC X(03).
002000             15  AGREEMENT-DESCRIPTION  PIC X(60).
