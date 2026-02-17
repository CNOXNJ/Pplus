000100*&DOS 01
000200*01  PRODUCER-PROFILE-REQUEST-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800* XG0710  CT07962 2006 INITIAL DEVELOPMENT -- LAYOUT USED TO     *
000900*                      REQUEST PROFILE INFORMATION FOR A GIVEN   *
001000*                      AGENT.                                    *
      * PPL0810 CT07962 2007 PUT COMPANY-CODE FIRST SO WHEN CXGMOKEY   * PPL0810
      *                      REDEFINES, COMPANY CODE WILL BE THE FIRST * PPL0810
      *                      FIELD IN BOTH COPYBOOKS.                  * PPL0810
001100*=================================================================
001200     05  PPXGM-PROFILE-REQUEST-KEY.
001300*        10  REQUEST-ID                     PIC X(15).             PPL0810
001400*        10  COMPANY-CODE                   PIC X(03).             PPL0810
               10  COMPANY-CODE                   PIC X(03).             PPL0810
               10  REQUEST-ID                     PIC X(15).             PPL0810
001500         10  PRODUCER-ID                    PIC X(10).
001600         10  EFFECTIVE-DATE.
001700             15  EFFECTIVE-YYYY             PIC 9(4).
001800             15  EFFECTIVE-MM               PIC 99.
001900             15  EFFECTIVE-DD               PIC 99.
002000         10  EFFECTIVE-DATE-NUM REDEFINES
002100             EFFECTIVE-DATE                 PIC 9(8).
002200         10  EFFECTIVE-DATE-ALFA REDEFINES
002300             EFFECTIVE-DATE                 PIC X(8).
